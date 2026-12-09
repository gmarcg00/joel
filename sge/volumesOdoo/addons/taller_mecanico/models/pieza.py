from odoo import models, fields, api
from odoo.exceptions import ValidationError

class Pieza(models.Model):
    _name = 'taller.pieza'
    _description = 'Pieza utilizada en reparaciones'

    nombre = fields.Char(string='Nombre', required=True)
    codigo = fields.Char(string='Código', required=True)
    precio_unitario = fields.Float(string='Precio unitario', required=True)

    reparacion_ids = fields.Many2many(
        comodel_name='taller.reparacion',
        relation='taller_reparacion_pieza_rel',
        column1='pieza_id',
        column2='reparacion_id',
        string='Reparaciones'
    )

    _sql_constraints = [
        ('unique_codigo', 'unique(codigo)', 'El código de la pieza debe ser único.')
    ]

    @api.constrains('precio_unitario')
    def _check_precio_unitario(self):
        for record in self:
            if record.precio_unitario <= 0:
                raise ValidationError('El precio unitario debe ser superior a 0.')