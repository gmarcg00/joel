from odoo import models, fields

class Cliente(models.Model):
    _name = 'taller.cliente'
    _description = 'Cliente del taller'

    name = fields.Char(string='Nombre', required=True)
    telefono = fields.Char(string='Teléfono')
    email = fields.Char(string='Email')
    direccion = fields.Text(string='Dirección')

    vehiculo_ids = fields.One2many(
        comodel_name='taller.vehiculo',
        inverse_name='cliente_id',
        string='Vehículos'
    )