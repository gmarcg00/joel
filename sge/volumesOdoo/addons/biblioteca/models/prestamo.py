# -*- coding: utf-8 -*-

from odoo import models, fields, api


class prestamo(models.Model):
    _name = 'biblioteca.prestamo'
    _description = 'biblioteca.prestamo'

    fecha_prestamo = fields.Date()
    fecha_devolucion = fields.Date()
    estado = fields.Selection([
        ('curso','En curso'),
        ('devuelto','Devuelto')
    ])

    socio_id = fields.Many2one(
        comodel_name='biblioteca.socio',
        string='Socio'
    )

    libro_id = fields.Many2one(
        comodel_name='biblioteca.libro',
        string='Libro'
    )